import React from 'react';
import { useNavigate } from 'react-router-dom';

export default function Dashboard() {
  const navigate = useNavigate();
  const username = localStorage.getItem('username') || 'User';

  const handleLogout = () => {
    localStorage.removeItem('username');
    navigate('/');
  };

  return (
    <div className="page-container">
      <div className="card dashboard-card">
        <h1>Dashboard</h1>
        <p className="subtitle">
          Welcome, <strong>{username}</strong>! You have successfully logged in.
        </p>
        <button onClick={handleLogout} className="btn-secondary">
          Logout
        </button>
      </div>
    </div>
  );
}
