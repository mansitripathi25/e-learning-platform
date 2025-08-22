import React, { useState } from "react";
import axios from "axios";

function Signup() {
  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  const handleSignup = async (e) => {
    e.preventDefault();
    try {
      await axios.post("http://localhost:8081/api/auth/signup", {
        name,
        email,
        password,
      });
      alert("Signup successful! Please login.");
      window.location.href = "/";
    } catch (err) {
      alert("Signup failed!");
    }
  };

  return (
    <div style={{ margin: "50px" }}>
      <h2>Signup</h2>
      <form onSubmit={handleSignup}>
        <input type="text" placeholder="Name" value={name}
          onChange={(e) => setName(e.target.value)} required /> <br /><br />
        <input type="email" placeholder="Email" value={email}
          onChange={(e) => setEmail(e.target.value)} required /> <br /><br />
        <input type="password" placeholder="Password" value={password}
          onChange={(e) => setPassword(e.target.value)} required /> <br /><br />
        <button type="submit">Signup</button>
      </form>
      <p>Already have an account? <a href="/">Login</a></p>
    </div>
  );
}

export default Signup;
