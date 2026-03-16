import Spinner from "react-bootstrap/Spinner";
import { useAppStore } from "@/store/appStore";

export default function GlobalLoading() {
  const globalLoading = useAppStore((state) => state.globalLoading);

  if (!globalLoading) {
    return null;
  }

  return (
    <div className="loading-overlay">
      <Spinner animation="border" />
    </div>
  );
}
