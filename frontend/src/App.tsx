import { RouterProvider } from "react-router-dom";
import GlobalLoading from "@/components/common/GlobalLoading";
import { useBootstrapAuth } from "@/hooks/useBootstrapAuth";
import { router } from "@/router";

export default function App() {
  useBootstrapAuth();

  return (
    <>
      <RouterProvider router={router} />
      <GlobalLoading />
    </>
  );
}
