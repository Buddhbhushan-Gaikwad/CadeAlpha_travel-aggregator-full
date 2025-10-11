import React from "react";
import { BrowserRouter, Routes, Route, NavLink } from "react-router-dom";
import Home from "./pages/Home";
import Results from "./pages/Results";
import Profile from "./pages/Profile";
import "./styles.css"; // make sure you import your CSS

export default function App() {
  return (
    <BrowserRouter>
      <header>
        <nav className="navbar">
          <NavLink to="/" className="nav-link">Home</NavLink>
          <NavLink to="/results?mode=cab" className="nav-link">Cabs</NavLink>
          <NavLink to="/results?mode=train" className="nav-link">Trains</NavLink>
          <NavLink to="/results?mode=bus" className="nav-link">Buses</NavLink>
          <NavLink to="/results?mode=flight" className="nav-link">Flights</NavLink>
          <NavLink to="/profile" className="nav-link">Profile</NavLink>
        </nav>
      </header>

      <div className="container">
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/results" element={<Results />} />
          <Route path="/profile" element={<Profile />} />
        </Routes>
      </div>
    </BrowserRouter>
  );
}
