import useAxios from "@/axios/useAxios";
import { useSafeRequest } from "@/axios/useHandleRequest";
import User, { LoginVoluntary, SignupVoluntary } from "@data/users/User";
import Voluntary from "@data/users/Voluntary";
import { useCallback } from "react";

const useAuthService = () => {
  const api = useAxios();
  const { safeRequest, silentRequest } = useSafeRequest();

  const signupVoluntary = useCallback(
    async (user: SignupVoluntary): Promise<Voluntary> =>
      safeRequest(() =>
        api.post<Voluntary>("auth/signup", user).then((res) => res.data),
      ),
    [api, safeRequest],
  );

  const loginVoluntary = useCallback(
    async (user: LoginVoluntary): Promise<User> =>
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
    [api, safeRequest],
  );

  const logoutVoluntary = useCallback(
    async (): Promise<void> =>
      safeRequest(() =>
        api.post<void>("/auth/logout").then((res) => res.data),
      ),
    [api, safeRequest],
  );

  return {
    signupVoluntary,
    loginVoluntary,
    getUser,
    logoutVoluntary,
  };
};

export default useAuthService;
