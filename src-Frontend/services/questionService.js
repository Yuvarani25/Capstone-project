import api from "./api";

export const addQuestion = async (questionData) => {
  const response = await api.post("/questions/add", questionData);
  return response.data;
};

export const getAllQuestions = async () => {
  const response = await api.get("/questions/getall");
  return response.data;
};