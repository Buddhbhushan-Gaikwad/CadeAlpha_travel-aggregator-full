import React from "react";
import "./OfferCard.css";

export default function OfferCard({ title, discount, image, description }) {
  return (
    <div className="offer-card">
      <img src={image} alt={title} className="offer-image" />

      <div className="offer-content">
        <h3>{discount} OFF</h3>
        <h4>{title}</h4>
        <p>{description}</p>
        <button className="book-now-btn">Book Now</button>
      </div>
    </div>
  );
}
