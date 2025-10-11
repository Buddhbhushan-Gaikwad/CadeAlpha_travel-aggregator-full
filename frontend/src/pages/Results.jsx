import React, { useEffect, useState } from "react";
import { useLocation } from "react-router-dom";
import SearchBar from "../components/SearchBar";
import "./Results.css";

export default function Results() {
  const location = useLocation();
  const queryParams = new URLSearchParams(location.search);
  const mode = queryParams.get("mode") || "all";

  const [loading, setLoading] = useState(false);
  const [responseMessage, setResponseMessage] = useState("");
  const [providers, setProviders] = useState([]);

  // Handler triggered by SearchBar when user clicks "Search"
  const handleSearch = async (payload) => {
    setLoading(true);
    setResponseMessage("");
    setProviders([]);

    try {
      const response = await fetch(
        "http://localhost:8080/api/auto-search/testMapping",
        {
          method: "POST",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify(payload),
        }
      );

      const result = await response.text();
      console.log("Server response:", result);

      // Example: check if backend sends JSON or plain text
      if (result.includes("{") && result.includes("}")) {
        try {
          const parsed = JSON.parse(result);
          setProviders(parsed);
        } catch {
          setResponseMessage(result);
        }
      } else {
        setResponseMessage(result || "Travel booking successful!");
      }
    } catch (error) {
      console.error("Error fetching:", error);
      setResponseMessage("Something went wrong. Please try again.");
    } finally {
      setLoading(false);
    }
  };

  // Section Header design logic
  const renderContent = () => {
    switch (mode) {
      case "cab":
        return {
          title: "Cabs Booking",
          desc: "Book your cab instantly and enjoy 50% off on your first ride!",
          bg: "#E3F2FD",
          color: "#1A237E",
        };
      case "train":
        return {
          title: "Train Reservations",
          desc: "Find and book trains easily with real-time availability and offers.",
          bg: "#F1F8E9",
          color: "#2E7D32",
        };
      case "bus":
        return {
          title: "Bus Tickets",
          desc: "Book buses across cities and get 40% off on selected routes.",
          bg: "#FFF3E0",
          color: "#E65100",
        };
      case "flight":
        return {
          title: "Flight Deals",
          desc: "Fly smart! Get amazing discounts on domestic and international flights.",
          bg: "#F3E5F5",
          color: "#6A1B9A",
        };
      default:
        return {
          title: "Search Results",
          desc: "Please select a travel mode from the navbar.",
          bg: "#ECEFF1",
          color: "#263238",
        };
    }
  };

  const content = renderContent();

  return (
    <div
      className="results-container"
      style={{ backgroundColor: content.bg, color: content.color }}
    >
      {/* Pass the search trigger function to SearchBar */}
      <SearchBar fixedMode={mode !== "all" ? mode : null} onSearch={handleSearch} />

      <h2>{content.title}</h2>
      <p>{content.desc}</p>

      {/* Response & loading states */}
      {loading ? (
        <p className="loading-text">Loading... please wait.</p>
      ) : responseMessage ? (
        <div className="response-box success">{responseMessage}</div>
      ) : providers.length > 0 ? (
        <div className="provider-list">
          {providers.map((p, i) => (
            <div key={p.providerId || i} className="provider-card">
              <h4>
                {p.name} ({p.rating}⭐)
              </h4>
              <button onClick={() => window.open(p.websiteUrl, "_blank")}>
                Book Now
              </button>
            </div>
          ))}
        </div>
      ) : (
        <p className="placeholder">Enter details above to start booking.</p>
      )}
    </div>
  );
}
