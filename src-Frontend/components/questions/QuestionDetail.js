import { useParams, useNavigate } from "react-router-dom";
import { getAISuggestedAnswer } from "../../utils/aiSuggestions";

function QuestionDetail() {
  const { id } = useParams();
  const navigate = useNavigate();

  // Dummy question data (later can be replaced by backend API)
  const question = {
    questionId: id,
    title: "Explain JWT authentication in simple terms",
    description:
      "Explain JWT authentication in simple terms and how it is used.",
    tags: "security, jwt",
  };

  // ✅ AI Suggested Answer (ONLY ONE declaration)
  const aiAnswer = getAISuggestedAnswer(question.title);

  return (
    <div className="container mt-4">
      {/* Question Card */}
      <div className="card mb-4">
        <div className="card-body">
          <h4>{question.title}</h4>
          <p>{question.description}</p>
          <span className="badge bg-secondary">
            Tags: {question.tags}
          </span>
        </div>
      </div>

      {/* ✅ AI Suggested Answer Section */}
      <div className="mt-4">
        <h5>🤖 AI Suggested Answer</h5>
        <div className="alert alert-info mt-2">
          {aiAnswer}
        </div>
      </div>

      {/* ✅ Question‑based Chat Button */}
      <button
        className="btn btn-outline-primary mt-3"
        onClick={() =>
          navigate(`/chat?room=${question.questionId}`)
        }
      >
        💬 Discuss this Question
      </button>
    </div>
  );
}

export default QuestionDetail;