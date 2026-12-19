import useAxios from "@/axios/useAxios";
import { useSafeRequest } from "@/axios/useHandleRequest";
import User, { LoginUser, SignupUser } from "@data/users/User";
import { useCallback } from "react";

const useAuthService = () => {
  const api = useAxios();
  const { safeRequest, silentRequest } = useSafeRequest();

  const signupUser = useCallback(
    async (user: SignupUser): Promise<User> =>
      safeRequest(() =>
        api.post<User>("auth/signup", user).then((res) => res.data),
      ),
    [api, safeRequest],
  );

  const loginUser = useCallback(
    async (user: LoginUser): Promise<User> =>
      safeRequest(() =>
        api.post<User>("auth/login", user).then((res) => res.data),
      ),
    [api, safeRequest],
  );

  const getUser = useCallback(
    async (): Promise<User> =>
      silentRequest(() =>
        api.get<User>("/auth/check").then((res) => res.data),
      ),
    [api, silentRequest],
  );

  const logoutUser = useCallback(
    async (): Promise<void> =>
      safeRequest(() =>
        api.post<void>("/auth/logout").then((res) => res.data),
      ),
    [api, safeRequest],
  );

  return {
    signupUser,
    loginUser,
    getUser,
    logoutUser,
  };
};

export default useAuthService;
