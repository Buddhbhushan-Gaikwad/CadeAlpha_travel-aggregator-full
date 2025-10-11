import React from "react";

export default function ResultCard({ item }) {
  return (
    <div className="card">
      <h3>{item.provider} ({item.mode})</h3>
      <p>{item.from} → {item.to}</p>
      <p>{item.departure} - {item.arrival} | {item.duration}</p>
      <p><b>₹{item.price}</b></p>
      <a href={item.bookingUrl} target="_blank" rel="noreferrer">
        <button className="btn">Book Now</button>
      </a>
    </div>
  );
}
