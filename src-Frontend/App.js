import { BrowserRouter, Routes, Route } from "react-router-dom";

import Login from "./components/auth/Login";
import Register from "./components/auth/Register";
import Dashboard from "./pages/Dashboard";

import AskQuestion from "./components/questions/AskQuestion";
import QuestionList from "./components/questions/QuestionList";
import QuestionDetail from "./components/questions/QuestionDetail";
import ProtectedRoute from "./components/auth/ProtectedRoute";
import ChatLayout from "./components/chat/ChatLayout";
import AdminDashboard from "./components/admin/AdminDashboard";

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Login />} />
        <Route path="/register" element={<Register />} />

       
        <Route path="/ask" element={<AskQuestion />} />

        <Route path="/questions/:id" element={<QuestionDetail />} />
        <Route
  path="/dashboard"
  element={
    <ProtectedRoute>
      <Dashboard />
    </ProtectedRoute>
  }
/>

<Route
  path="/questions"
  element={
    <ProtectedRoute>
      <QuestionList />
    </ProtectedRoute>
  }
/>
        <Route path="/chat" element={<ChatLayout />} />
        <Route path="/admin" element={<AdminDashboard />} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
