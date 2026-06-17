import ChatInput from "./ChatInput";

function ChatWindow() {
  const messages = [
    { from: "user", text: "What is Java?", time: "10:30 AM" },
    {
      from: "ai",
      text:
        "Java is a high-level, class-based, object-oriented programming language designed to have as few implementation dependencies as possible.",
      time: "10:30 AM",
    },
    { from: "user", text: "What are the features of Java?", time: "10:31 AM" },
    {
      from: "ai",
      text:
        "Some important features of Java are:\n• Object-Oriented\n• Platform Independent\n• Secure\n• Robust\n• Multithreaded\n• Portable\n• High Performance",
      time: "10:31 AM",
    },
  ];

  return (
    <div className="d-flex flex-column flex-grow-1 bg-light">
      
      {/* Header */}
      <div className="border-bottom p-3 bg-white">
        <h5 className="mb-0">DoConnect AI</h5>
        <small className="text-muted">Your AI Study Companion</small>
      </div>

      {/* Messages */}
      <div className="flex-grow-1 p-4" style={{ overflowY: "auto" }}>
        {messages.map((msg, index) => (
          <div
            key={index}
            className={`mb-4 d-flex ${
              msg.from === "user"
                ? "justify-content-end"
                : "justify-content-start"
            }`}
          >
            <div
              className={`p-3 rounded ${
                msg.from === "user"
                  ? "bg-primary text-white"
                  : "bg-white border"
              }`}
              style={{ maxWidth: "70%", whiteSpace: "pre-line" }}
            >
              <p className="mb-1">{msg.text}</p>
              <small className="text-muted">{msg.time}</small>
            </div>
          </div>
        ))}
      </div>

      {/* Input */}
      <ChatInput />
    </div>
  );
}

export default ChatWindow;