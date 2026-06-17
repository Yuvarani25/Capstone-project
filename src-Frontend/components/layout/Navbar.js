import { Link } from "react-router-dom";

function Navbar() {
  return (
    <nav className="navbar navbar-dark bg-dark px-3">
      <Link className="navbar-brand" to="/dashboard">
        DoConnectAI
      </Link>

      <div>
        <Link className="btn btn-outline-light btn-sm me-2" to="/chat">
          Chat
        </Link>
        <Link className="btn btn-outline-light btn-sm" to="/">
          Logout
        </Link>
      </div>
    </nav>
  );
}

export default Navbar;