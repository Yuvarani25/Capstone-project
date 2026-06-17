import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
 import { loginUser } from "../../services/authService";
function Login() {
  const navigate = useNavigate();

  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");



const handleLogin = async (e) => {
  e.preventDefault();

  try {
    const token = await loginUser({ email, password });

    if (token) {
  localStorage.setItem("token", token);
  localStorage.setItem("loggedUser", email);

  // ✅ Store list of logged-in users
  const users = JSON.parse(localStorage.getItem("loggedUsers")) || [];

  if (!users.includes(email)) {
    users.push(email);
    localStorage.setItem("loggedUsers", JSON.stringify(users));
  }

  navigate("/dashboard");
}

    // ✅ Simple admin check
    if (email === "admin@gmail.com") {
      localStorage.setItem("role", "ADMIN");
    } else {
      localStorage.setItem("role", "USER");
    }

    navigate("/dashboard");
  } catch {
    alert("Login failed");
  }
};

  return (
    <div
      className="d-flex align-items-center justify-content-center"
      style={{ minHeight: "100vh", background: "#f2f4ff" }}
    >
      <div className="card shadow-lg p-4" style={{ width: "400px", borderRadius: "12px" }}>
        
        {/* Header */}
        <div className="text-center mb-4">
          <h4 className="fw-bold text-primary">🤖 DoConnect AI</h4>
          <p className="text-muted">Your AI Study Companion</p>
        </div>

        <h5 className="text-center mb-3">Welcome Back!</h5>

        {/* Login Form */}
        <form onSubmit={handleLogin}>
          <div className="mb-3">
            <label className="form-label">Email</label>
            <input
              type="email"
              className="form-control"
              placeholder="Enter your email"
              value={email}
              onChange={(e) => setEmail(e.target.value)}
            />
          </div>

          <div className="mb-3">
            <label className="form-label">Password</label>
            <input
              type="password"
              className="form-control"
              placeholder="Enter your password"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
            />
          </div>

          <div className="text-end mb-3">
            <small className="text-primary" style={{ cursor: "pointer" }}>
              Forgot Password?
            </small>
          </div>

          <button className="btn btn-primary w-100">
            Login
          </button>
        </form>

        <hr />

        <p className="text-center mb-0">
          Don’t have an account?{" "}
          <Link to="/register" className="text-primary fw-semibold">
            Sign up
          </Link>
        </p>
      </div>
    </div>
  );
}

export default Login;