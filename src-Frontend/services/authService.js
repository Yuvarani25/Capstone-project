import api from "./api";

export const loginUser = async (loginData) => {
  const response = await api.post("/users/login", loginData);
  return response.data; // JWT token
};

export const registerUser = async (userData) => {
  const response = await api.post("/users/add", userData);
  return response.data;
};