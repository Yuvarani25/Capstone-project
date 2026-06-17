import { useEffect, useState } from "react";
import AppLayout from "../layout/AppLayout";
import { getAllUsers } from "../../services/adminService";

function AdminDashboard() {
  const [users, setUsers] = useState([]);

 useEffect(() => {
  getAllUsers()
    .then((data) => {
      // ✅ Ensure users is always an array
      if (Array.isArray(data)) {
        setUsers(data);
      } else {
        setUsers([]);
      }
    })
    .catch(() => alert("Failed to load users"));
}, []);

  return (
    <AppLayout>
      <div className="container mt-4">
        <h3>Admin Panel – Logged-in Users</h3>

        {users.length === 0 ? (
          <p>No users found</p>
        ) : (
          <table className="table table-bordered mt-3">
            <thead className="table-dark">
              <tr>
                <th>#</th>
                <th>User Email</th>
              </tr>
            </thead>

            <tbody>
  {users.map((user, index) => (
    <tr key={index}>
      <td>{index + 1}</td>
      <td>{user}</td>
    </tr>
  ))}
</tbody>

          </table>
        )}
      </div>
    </AppLayout>
  );
}

export default AdminDashboard;