export const getAISuggestedAnswer = (questionText) => {
  if (!questionText) return "";

  const q = questionText.toLowerCase();

  if (q.includes("jwt")) {
    return `JWT (JSON Web Token) is a secure way to transmit information between a client and a server.
It is mainly used for authentication and authorization.
After login, the server generates a token and the client sends it with every request.`;
  }

  if (q.includes("java")) {
    return `Java is an object-oriented and platform-independent programming language.
It is widely used in enterprise applications.`;
  }

  if (q.includes("spring")) {
    return `Spring Boot simplifies backend development using auto-configuration and embedded servers.`;
  }

  return `This question can be answered by explaining the core concept with simple examples.`;
};