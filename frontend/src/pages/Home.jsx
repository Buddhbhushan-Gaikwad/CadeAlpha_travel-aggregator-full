import React, { useState, useEffect } from "react";
import SearchBar from "../components/SearchBar";
import OfferCard from "../components/OfferCard";
import img1 from "../assets/img1.jpg";
import img2 from "../assets/img2.jpg";
import img3 from "../assets/img3.jpg";
import img4 from "../assets/img4.jpg";
import "./Home.css";

export default function Home() {
  const images = [img1, img2, img3, img4];
  const [current, setCurrent] = useState(0);

  useEffect(() => {
    const interval = setInterval(() => {
      setCurrent((prev) => (prev + 1) % images.length);
    }, 3000); // 3 सेकंड में image बदलेगी
    return () => clearInterval(interval);
  }, [images.length]);

  return (
    <div>
      <div className="home-container">
        {/* Background Image */}
        <div
          className="background-slider"
          style={{ backgroundImage: `url(${images[current]})` }}
        ></div>

        {/* Overlay Content */}
        <div className="overlay-content">
          <h2>Welcome to Travel Aggregator</h2>
          <p>Search across Cabs, Buses, Trains & Flights from one place.</p>

        </div>
      </div>
      <div className="home-2-section">
        <h2>Exclusive Offers</h2>
        <div className="offer-list">
          <OfferCard
            title="Cabs Booking"
            discount="50%"
            image={img1}
            description="Grab 50% off on your first cab ride!"
          />
          <OfferCard
            title="Bus Tickets"
            discount="40%"
            image={img3}
            description="Save big on intercity bus tickets!"
          />
          <OfferCard
            title="Train Reservations"
            discount="30%"
            image={img2}
            description="Book trains with up to 30% discount."
          />
          <OfferCard
            title="Flight Deals"
            discount="45%"
            image={img4}
            description="Fly anywhere with 45% off on flights!"
          />
        </div>
      </div>
    </div>
  );
}
