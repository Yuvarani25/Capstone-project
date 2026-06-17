import { useNavigate } from "react-router-dom";
import { useUI } from "../../context/UIContext";

function ChatSidebar({ permanent = false }) {
  const navigate = useNavigate();
  const { darkMode, setDarkMode, setSidebarOpen } = useUI();

  // ✅ Navigation helper
  const go = (path) => {
    navigate(path);
    if (!permanent) setSidebarOpen(false);
  };

  // ✅ Logout
  const logout = () => {
    localStorage.clear();
    navigate("/");
  };

  const role = localStorage.getItem("role");

  return (
    <div className="sidebar p-4 d-flex flex-column">
      
      {/* ✅ Logo */}
      <div className="d-flex align-items-center mb-4">
        <i className="bi bi-robot fs-4 text-primary me-2"></i>
        <div>
          <strong>DoConnect AI</strong>
          <div className="text-muted small">
            Your intelligent discussion partner
          </div>
        </div>
      </div>

      {/* ✅ New Chat */}
      <button
        className="btn btn-primary mb-4 d-flex align-items-center justify-content-center"
        onClick={() => go("/chat")}
      >
        <i className="bi bi-plus-lg me-2"></i>
        New Chat
      </button>

      {/* ✅ Menu Items */}
      <div className="mb-3 sidebar-item" onClick={() => go("/dashboard")}>
        <i className="bi bi-house me-2"></i> Home
      </div>

      <div className="mb-3 sidebar-item" onClick={() => go("/questions")}>
        <i className="bi bi-question-circle me-2"></i> Questions
      </div>

      <div className="mb-3 sidebar-item" onClick={() => go("/ask")}>
        <i className="bi bi-pencil-square me-2"></i> Ask Question
      </div>

      <div className="mb-3 sidebar-item" onClick={() => go("/chat")}>
        <i className="bi bi-chat-dots me-2"></i> Chat
      </div>

      {/* ✅ ✅ ADMIN (ONLY SHOW FOR ADMIN) */}
      {role === "ADMIN" && (
        <div className="mb-3 sidebar-item" onClick={() => go("/admin")}>
          <i className="bi bi-shield-check me-2"></i> Admin
        </div>
      )}

      {/* ✅ Bottom Section */}
      <div className="mt-auto">

        {/* ✅ Dark Mode */}
        <div
          className="d-flex justify-content-between align-items-center mb-3"
          style={{ cursor: "pointer" }}
          onClick={() => setDarkMode(!darkMode)}
        >
          <span>
            <i className="bi bi-moon me-2"></i> Dark Mode
          </span>

          <div
            style={{
              width: "42px",
              height: "22px",
              borderRadius: "20px",
              background: darkMode ? "#4f46e5" : "#e5e7eb",
              position: "relative",
              transition: "background 0.3s",
            }}
          >
            <div
              style={{
                width: "18px",
                height: "18px",
                borderRadius: "50%",
                background: "#fff",
                position: "absolute",
                top: "2px",
                left: darkMode ? "22px" : "2px",
                transition: "left 0.3s",
              }}
            />
          </div>
        </div>

        {/* ✅ Logout */}
        <button
          className="btn btn-danger w-100 d-flex align-items-center justify-content-center"
          onClick={logout}
        >
          <i className="bi bi-box-arrow-right me-2"></i>
          Logout
        </button>

      </div>
    </div>
  );
}

export default ChatSidebar;