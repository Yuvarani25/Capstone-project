import { useState } from "react";

function ChatInput() {
  const [message, setMessage] = useState("");

  const sendMessage = () => {
    if (!message.trim()) return;
    console.log("Message:", message);
    setMessage("");
  };

  return (
    <div className="p-3 border-top bg-white d-flex">
      <input
        className="form-control me-2"
        placeholder="Type your message..."
        value={message}
        onChange={(e) => setMessage(e.target.value)}
      />
      <button className="btn btn-primary" onClick={sendMessage}>
        ➤
      </button>
    </div>
  );
}

export default ChatInput;