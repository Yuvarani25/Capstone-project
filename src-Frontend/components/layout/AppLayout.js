import ChatSidebar from "../chat/ChatSidebar";

function AppLayout({ children }) {
  return (
    <div className="d-flex" style={{ height: "100vh" }}>
      <ChatSidebar />
      <div
        className="flex-grow-1 p-4"
        style={{ overflowY: "auto" }}
      >
        {children}
      </div>
    </div>
  );
}

export default AppLayout;