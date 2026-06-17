import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { registerUser } from "../../services/authService";
function Register() {
  const navigate = useNavigate();

  const [form, setForm] = useState({
    fullname: "",
    email: "",
    username: "",
    password: "",
    confirmPassword: "",
  });

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };



const handleRegister = async (e) => {
  e.preventDefault();

  try {
    await registerUser({
      username: form.username,
      email: form.email,
      password: form.password,
      role: "USER"
    });

    alert("Account created successfully");
    navigate("/"); // go to login
  } catch (error) {
    alert("Registration failed");
  }
};

  return (
    <div
      className="d-flex align-items-center justify-content-center"
      style={{ minHeight: "100vh", background: "#f2f4ff" }}
    >
      <div className="card shadow-lg p-4" style={{ width: "450px", borderRadius: "12px" }}>
        
        {/* Header */}
        <div className="text-center mb-4">
          <h4 className="fw-bold text-primary">🤖 DoConnect AI</h4>
          <p className="text-muted">Your AI Study Companion</p>
        </div>

        <h5 className="text-center mb-3">Create New Account</h5>

        <form onSubmit={handleRegister}>
          <div className="mb-2">
            <label className="form-label">Full Name</label>
            <input
              className="form-control"
              name="fullname"
              placeholder="Enter your full name"
              onChange={handleChange}
            />
          </div>

          <div className="mb-2">
            <label className="form-label">Email</label>
            <input
              className="form-control"
              name="email"
              type="email"
              placeholder="Enter your email"
              onChange={handleChange}
            />
          </div>

          <div className="mb-2">
            <label className="form-label">Username</label>
            <input
              className="form-control"
              name="username"
              placeholder="Choose a username"
              onChange={handleChange}
            />
          </div>

          <div className="mb-2">
            <label className="form-label">Password</label>
            <input
              type="password"
              className="form-control"
              name="password"
              placeholder="Create a password"
              onChange={handleChange}
            />
          </div>

          <div className="mb-3">
            <label className="form-label">Confirm Password</label>
            <input
              type="password"
              className="form-control"
              name="confirmPassword"
              placeholder="Confirm your password"
              onChange={handleChange}
            />
          </div>

          <div className="form-check mb-3">
            <input className="form-check-input" type="checkbox" />
            <label className="form-check-label">
              I agree to the <span className="text-primary">Terms & Privacy</span>
            </label>
          </div>

          <button className="btn btn-primary w-100">
            Create Account
          </button>
        </form>

        <p className="text-center mt-3 mb-0">
          Already have an account?{" "}
          <Link to="/" className="text-primary fw-semibold">
            Login
          </Link>
        </p>
      </div>
    </div>
  );
}

export default Register;