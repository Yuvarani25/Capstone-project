import ChatSidebar from "./ChatSidebar";
import ChatWindow from "./ChatWindow";
import { useLocation } from "react-router-dom";
function ChatLayout() {
  const location = useLocation();
const params = new URLSearchParams(location.search);
const roomId = params.get("room") || 1;

  return (
    <div className="d-flex" style={{ height: "100vh" }}>
      <ChatSidebar />
      <ChatWindow />
    </div>
  );
}

export default ChatLayout;