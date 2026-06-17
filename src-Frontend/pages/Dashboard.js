import AppLayout from "../components/layout/AppLayout";
import { useNavigate } from "react-router-dom";

function Dashboard() {
  const navigate = useNavigate();

  return (
    <AppLayout home>
      <div className="page-container text-center">
        {/* Welcome */}
        <div className="welcome-icon">🤖</div>

        <h2 className="fw-bold">
          Welcome to <span className="text-primary">DoConnectAI</span>
        </h2>

        <p className="text-muted mb-5">
          Your intelligent discussion partner
        </p>

        {/* Cards */}
        <div className="row g-4">
          <div className="col-md-6">
            <div className="home-card" onClick={() => navigate("/ask")}>
              <div>
                <h6>Ask Question</h6>
                <small className="text-muted">
                  Get answers to your questions from AI
                </small>
              </div>
              <div className="home-card-icon" style={{ background: "#ede9fe" }}>
                ❓
              </div>
            </div>
          </div>

          <div className="col-md-6">
            <div className="home-card" onClick={() => navigate("/questions")}>
              <div>
                <h6>Questions</h6>
                <small className="text-muted">
                  Browse and explore community questions
                </small>
              </div>
              <div className="home-card-icon" style={{ background: "#e0f2fe" }}>
                💬
              </div>
            </div>
          </div>

          <div className="col-md-6">
            <div className="home-card" onClick={() => navigate("/chat")}>
              <div>
                <h6>Chat</h6>
                <small className="text-muted">
                  Have a conversation with AI Assistant
                </small>
              </div>
              <div className="home-card-icon" style={{ background: "#dcfce7" }}>
                🧠
              </div>
            </div>
          </div>

          <div className="col-md-6">
            <div className="home-card" onClick={() => navigate("/admin")}>
              <div>
                <h6>Admin</h6>
                <small className="text-muted">
                  Manage system and application settings
                </small>
              </div>
              <div className="home-card-icon" style={{ background: "#fff7ed" }}>
                🛡
              </div>
            </div>
          </div>
        </div>
      </div>
    </AppLayout>
  );
}

export default Dashboard;
