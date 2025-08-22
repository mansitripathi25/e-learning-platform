import React, { useEffect, useState } from "react";
import axios from "axios";

function Dashboard() {
  const [courses, setCourses] = useState([]);

  useEffect(() => {
    const token = localStorage.getItem("token");

    axios.get("http://localhost:8081/api/courses", {
      headers: { Authorization: `Bearer ${token}` }
    })
      .then((res) => setCourses(res.data))
      .catch(() => alert("Failed to load courses"));
  }, []);

  return (
    <div style={{ margin: "50px" }}>
      <h2>Dashboard - Courses</h2>
      <ul>
        {courses.map((c, index) => (
          <li key={index}>{c.name} - {c.description}</li>
        ))}
      </ul>
    </div>
  );
}

export default Dashboard;
