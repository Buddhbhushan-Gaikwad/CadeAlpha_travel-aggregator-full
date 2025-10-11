import React, { useState, useEffect } from "react";

export default function SearchBar({ fixedMode, onSearch }) {
  const [from, setFrom] = useState("");
  const [to, setTo] = useState("");
  const [date, setDate] = useState("");
  const [mode, setMode] = useState(fixedMode || "all");

  useEffect(() => {
    setMode(fixedMode || "all");
  }, [fixedMode]);

  const handleSearch = () => {
    const payload = { from, to, date, mode };
    console.log("Sending payload:", payload);

    if (onSearch) onSearch(payload); // Send to Results.jsx
  };

  return (
    <div className="search-bar">
      <div className="inputs">
        <input
          type="text"
          placeholder="From"
          value={from}
          onChange={(e) => setFrom(e.target.value)}
        />
        <input
          type="text"
          placeholder="To"
          value={to}
          onChange={(e) => setTo(e.target.value)}
        />
        {/* ✅ Custom Date Picker <div className="custom-date" onClick={() => document.getElementById("hiddenDate").showPicker()}> <label className="date-label"> Travel Date <span className="arrow">▼</span> </label> {formatted ? ( <div className="date-display"> <span className="date-day">{formatted.day}</span> <span className="date-month"> {formatted.month}'{formatted.year} </span> <div className="date-weekday">{formatted.weekday}</div> </div> ) : ( <div className="placeholder">Select date</div> )} <input id="hiddenDate" type="date" value={date} onChange={(e) => setDate(e.target.value)} className="hidden-date" /> </div> */}

        <select value={mode} disabled>
          <option value="all">All</option>
          <option value="cab">Cab</option>
          <option value="bus">Bus</option>
          <option value="train">Train</option>
          <option value="flight">Flight</option>
          <option value="hotel">Hotel</option>
        </select>

        <button onClick={handleSearch}>Search</button>
      </div>
    </div>
  );
}
