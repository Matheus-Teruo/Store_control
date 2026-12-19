import useAxios from "@/axios/useAxios";
import { useSafeRequest } from "@/axios/useHandleRequest";
import User, { UserDetails, UserSummary, UserUpdate } from "@data/users/User";
import { useCallback } from "react";

const useUserService = () => {
  const api = useAxios();
  const { safeRequest } = useSafeRequest();

  const readUser = useCallback(
    async (userUuid: string): Promise<UserDetails> =>
      safeRequest(() =>
        api.get<UserDetails>(`users/${userUuid}`).then((res) => res.data),
      ),
    [api, safeRequest],
  );

  const listUser = useCallback(
    async (): Promise<UserSummary> =>
      safeRequest(() =>
        api.get<UserSummary>("users/list").then((res) => res.data),
      ),
    [api, safeRequest],
  );

  const updateUser = useCallback(
    async (updateUser: UserUpdate): Promise<UserDetails> =>
      safeRequest(() =>
        api.put<UserDetails>("/users", updateUser).then((res) => res.data),
      ),
    [api, safeRequest],
  );

  const updatePassword = useCallback(
    async (voluntaryUuid: string): Promise<User> =>
      safeRequest(() =>
        api
          .put<User>("/users/forgot-password", {
            uuid: voluntaryUuid,
          })
          .then((res) => res.data),
      ),
    [api, safeRequest],
  );

  return {
    readUser,
    listUser,
    updateUser,
    updatePassword,
  };
};

export default useUserService;