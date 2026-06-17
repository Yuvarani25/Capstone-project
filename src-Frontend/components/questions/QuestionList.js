import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { getAllQuestions } from "../../services/questionService";
import AppLayout from "../layout/AppLayout";

function QuestionList() {
  const [questions, setQuestions] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    getAllQuestions()
      .then((res) => setQuestions(res))
      .catch(() => alert("Unauthorized or error loading questions"));
  }, []);

  return (
    <AppLayout>
      <h4 className="mb-4">Questions</h4>

      {questions.map((q) => (
        <div
          key={q.questionId}
          className="soft-card p-4 mb-3"
          style={{ cursor: "pointer" }}
          onClick={() => navigate(`/questions/${q.questionId}`)}
        >
          <h5>{q.title}</h5>
          <small className="text-muted">
            {q.description}
          </small>
        </div>
      ))}
    </AppLayout>
  );
}

export default QuestionList;
