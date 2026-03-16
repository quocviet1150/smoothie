import Card from "react-bootstrap/Card";
import ListGroup from "react-bootstrap/ListGroup";
import { useAuth } from "@/hooks/useAuth";

export default function DashboardPage() {
  const { user, accessToken, refreshToken } = useAuth();

  return (
    <Card>
      <Card.Body>
        <h3 className="mb-3">Dashboard</h3>
        <p className="text-muted">Đây là protected route. Bạn chỉ vào được khi đã đăng nhập.</p>
        <ListGroup>
          <ListGroup.Item>
            <strong>Name:</strong> {user?.name ?? "-"}
          </ListGroup.Item>
          <ListGroup.Item>
            <strong>Email:</strong> {user?.email ?? "-"}
          </ListGroup.Item>
          <ListGroup.Item>
            <strong>Access Token:</strong> {accessToken ? "Saved in cookie + store" : "-"}
          </ListGroup.Item>
          <ListGroup.Item>
            <strong>Refresh Token:</strong> {refreshToken ? "Saved in cookie + store" : "-"}
          </ListGroup.Item>
        </ListGroup>
      </Card.Body>
    </Card>
  );
}
