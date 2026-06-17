import { useState } from "react";
import { addQuestion } from "../../services/questionService";
import AppLayout from "../layout/AppLayout";
import { useNavigate } from "react-router-dom";

function AskQuestion() {
  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");
  const [tags, setTags] = useState("");
  const navigate = useNavigate();

  const submitQuestion = async () => {
    try {
      await addQuestion({
        title,
        description,
        tags,
        userId: 1 // later take from token
      });
      navigate("/questions");
    } catch (e) {
      alert("Failed to add question");
    }
  };

  return (
    <AppLayout>
      <h4>Ask a Question</h4>

      <input
        className="form-control mb-3"
        placeholder="Title"
        value={title}
        onChange={(e) => setTitle(e.target.value)}
      />

      <textarea
        className="form-control mb-3"
        placeholder="Description"
        value={description}
        onChange={(e) => setDescription(e.target.value)}
      />

      <input
        className="form-control mb-3"
        placeholder="Tags"
        value={tags}
        onChange={(e) => setTags(e.target.value)}
      />

      <button className="btn btn-primary" onClick={submitQuestion}>
        Post Question
      </button>
    </AppLayout>
  );
}

export default AskQuestion;