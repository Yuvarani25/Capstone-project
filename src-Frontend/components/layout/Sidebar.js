import { useNavigate } from "react-router-dom";
import { useUI } from "../../context/UIContext";

function Sidebar({ permanent = false }) {
  const { darkMode, setDarkMode, setSidebarOpen } = useUI();
  const navigate = useNavigate();

  const go = (path) => {
    navigate(path);
    if (!permanent) setSidebarOpen(false);
  };

  return (
    <div className="sidebar p-4 d-flex flex-column">
      <h5 className="fw-bold mb-4">DoConnect AI</h5>

      <button className="btn btn-primary mb-4">＋ New Chat</button>

      <div className="mb-3" onClick={() => go("/dashboard")}>🏠 Home</div>
      <div className="mb-3" onClick={() => go("/questions")}>❓ Questions</div>
      <div className="mb-3" onClick={() => go("/ask")}>✍ Ask Question</div>
      <div className="mb-3" onClick={() => go("/chat")}>💬 Chat</div>
      <div className="mb-3" onClick={() => go("/admin")}>🛠 Admin</div>

      <div className="mt-auto">
        <div className="d-flex justify-content-between align-items-center mb-3">
          <span>Dark Mode</span>
          <input
            type="checkbox"
            checked={darkMode}
            onChange={() => setDarkMode(!darkMode)}
          />
        </div>

        <button
          className="btn btn-danger w-100"
          onClick={() => {
            localStorage.clear();
            navigate("/");
          }}
        >
          Logout
        </button>
      </div>
    </div>
  );
}

export default Sidebar;
