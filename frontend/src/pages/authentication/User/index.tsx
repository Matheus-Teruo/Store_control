import styles from "./User.module.scss";
import { ReactElement, useEffect, useReducer, useState } from "react";
import Button from "@/components/utils/Button";
import Input from "@/components/utils/AuthInput";
import { UserDetails, UserRole } from "@data/users/User";
import { useUserContext } from "@context/UserContext/useUserContext";
import { useNavigate } from "react-router-dom";
import {
  MessageType,
  useAlertsContext,
} from "@context/AlertsContext/useAlertsContext";
import { isUserLogged, isUserUnlogged } from "@/utils/checkAuthentication";
import { initialUserState, userReducer } from "@reducer/users/userReducer";
import {
  AwardSVG,
  CheckSVG,
  CircleSVG,
  FaceFrownSVG,
  FaceMehSVG,
  FaceSmileSVG,
  LockPadCloseSVG,
  LockPadOpenSVG,
  ToolSVG,
  UserCheckSVG,
  UserSVG,
  UserXSVG,
  XSVG,
} from "@/assets/svg";
import { ButtonHTMLType } from "@/components/utils/Button/ButtonHTMLType";
import { isApiError, mapFieldErrors } from "@/utils/checkApiResponse";
import useUserService from "@service/users/useUserService";

const userInitialValue: UserDetails = {
  uuid: "",
  username: "",
  fullname: "",
  userRole: UserRole.USER,
};

const UserRoleMetadata: Record<
  UserRole,
  { label: string; icon: ReactElement }
> = {
  [UserRole.USER]: {
    label: "Normal",
    icon: <CircleSVG />,
  },
  [UserRole.MANAGEMENT]: {
    label: "Gerente",
    icon: <AwardSVG />,
  },
  [UserRole.ADMIN]: {
    label: "Administrador",
    icon: <ToolSVG />,
  },
};

function User() {
  const [userProperties, setUserProperties] = useState<UserDetails>(
    userInitialValue,
  );
  const [state, dispatch] = useReducer(userReducer, initialUserState);
  const [update, setUpdate] = useState<
    "username" | "fullname" | "password" | ""
  >("");
  const [messageError, setMessageError] = useState<Record<string, string>>({});
  const [waitingFetch, setWaitingFetch] = useState<
    "username" | "fullname" | "password" | ""
  >("");
  const [touched, setTouched] = useState<boolean>(false);
  const { addNotification } = useAlertsContext();
  const { user, logout } = useUserContext();
  const { readUser, updateUser } = useUserService();
  const navigate = useNavigate();

  useEffect(() => {
    const fetchVoluntary = async () => {
      if (isUserLogged(user)) {
        const userResponse = await readUser(user.uuid);
        if (userResponse) {
          setUserProperties(userResponse);
        }
      } else if (isUserUnlogged(user)) {
        navigate("/");
      }
    };
    fetchVoluntary();
  }, [user, navigate, readUser]);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      setWaitingFetch(update);
      setTouched(false);
      const userResponse = await updateUser({
        uuid: userProperties.uuid,
        username: update === "username" ? state.username : undefined,
        password: update === "password" ? state.password : undefined,
        fullname: update === "fullname" ? state.fullname : undefined,
      });
      addNotification({
        title: "Update Success",
        message: `Update ${update}: ${update === "username" ? state.username : update === "password" ? "successful" : update === "fullname" ? state.fullname : ""}`,
        type: MessageType.OK,
      });
      dispatch({ type: "RESET" });
      setUpdate("");
      setUserProperties(userResponse);
    } catch (error: unknown) {
      if (isApiError(error)) setMessageError(mapFieldErrors(error.fields));
    } finally {
      setTouched(true);
      setWaitingFetch("");
    }
  };

  const handleUpdate = (value: "username" | "fullname" | "password" | "") => {
    setTouched(false);
    setUpdate(value);
  };

  const handleLogout = async () => {
    logout();
    navigate("/");
  };

  return (
    <form onSubmit={handleSubmit} className={styles.form}>
      <div className={styles.field}>
        <p className={styles.title}>Usuário</p>
        {update !== "username" ? (
          <div
            className={styles.value}
            onClick={() => handleUpdate("username")}
          >
            <UserSVG />
            <p>{userProperties.username}</p>
          </div>
        ) : (
          <div className={styles.update}>
            <Input
              value={state.username}
              onChange={(e) =>
                dispatch({ type: "SET_USERNAME", payload: e.target.value })
              }
              ComponentUntouched={UserSVG}
              ComponentAccepted={UserCheckSVG}
              ComponentRejected={UserXSVG}
              id="username"
              placeholder="Alterar Usuário"
              isRequired
              showStatus={touched}
              message={messageError["username"]}
            />
            <Button
              className={styles.buttonCancel}
              onClick={() => handleUpdate("")}
            >
              <XSVG />
            </Button>
            <Button
              type={ButtonHTMLType.Submit}
              loading={waitingFetch === "username"}
            >
              <CheckSVG />
            </Button>
          </div>
        )}
      </div>
      <div className={styles.field}>
        <p className={styles.title}>Nome Completo</p>
        {update !== "fullname" ? (
          <div
            className={styles.value}
            onClick={() => handleUpdate("fullname")}
          >
            <FaceSmileSVG />
            <p>{userProperties.fullname}</p>
          </div>
        ) : (
          <div className={styles.update}>
            <Input
              value={state.fullname}
              onChange={(e) =>
                dispatch({ type: "SET_FULLNAME", payload: e.target.value })
              }
              ComponentUntouched={FaceMehSVG}
              ComponentAccepted={FaceSmileSVG}
              ComponentRejected={FaceFrownSVG}
              id="fullname"
              placeholder="Alterar Nome Completo"
              isRequired
              showStatus={touched}
              message={messageError["fullname"]}
            />
            <Button
              className={styles.buttonCancel}
              onClick={() => handleUpdate("")}
            >
              <XSVG />
            </Button>
            <Button
              type={ButtonHTMLType.Submit}
              loading={waitingFetch === "fullname"}
            >
              <CheckSVG />
            </Button>
          </div>
        )}
      </div>
      {/* <div className={styles.field}>
        <p className={styles.title}>Função</p>
        {userProperties.summaryFunction ? (
          <div className={styles.value}>
            <BadgeSVG />
            <p>{userProperties.summaryFunction.typeOfFunction}</p>
            <p>{userProperties.summaryFunction.functionName}</p>
          </div>
        ) : (
          <div className={styles.value}>
            <BadgeSVG />
            <p className={styles.functionNone}>Sem função</p>
          </div>
        )}
      </div> */}
      <div className={styles.field}>
        <p className={styles.title}>Permissão</p>
        <div className={styles.value}>
          {UserRoleMetadata[userProperties.userRole].icon}
          <p>{UserRoleMetadata[userProperties.userRole].label}</p>
        </div>
      </div>
      <div className={styles.field}>
        {update !== "password" ? (
          <div className={styles.footer}>
            <Button
              className={styles.buttonFooter}
              onClick={() => handleUpdate("password")}
            >
              Alterar Senha
            </Button>
            <Button className={styles.buttonFooter} onClick={handleLogout}>
              Sair da conta
            </Button>
          </div>
        ) : (
          <>
            <p>Editar Senha</p>
            <div className={styles.valuePassword}>
              <Input
                value={state.password}
                onChange={(e) =>
                  dispatch({ type: "SET_PASSWORD", payload: e.target.value })
                }
                ComponentUntouched={LockPadOpenSVG}
                ComponentAccepted={LockPadCloseSVG}
                ComponentRejected={LockPadOpenSVG}
                id="password"
                placeholder="Nova Senha"
                isSecret
                isRequired
                showStatus={touched}
                message={messageError["password"]}
              />
            </div>
            <div className={styles.valuePassword}>
              <Input
                value={state.confirmPassword}
                onChange={(e) =>
                  dispatch({
                    type: "SET_CONFIRM_PASSWORD",
                    payload: e.target.value,
                  })
                }
                ComponentUntouched={LockPadOpenSVG}
                ComponentAccepted={LockPadCloseSVG}
                ComponentRejected={LockPadOpenSVG}
                id="confirmPassword"
                placeholder="Confirmar Nova Senha"
                isSecret
                isRequired
                onlyStatus
                showStatus={touched}
                message={messageError["password"]}
              />
            </div>
            <div className={styles.updateFooter}>
              <Button
                className={styles.buttonCancel}
                onClick={() => handleUpdate("")}
              >
                <XSVG />
              </Button>
              <Button
                type={ButtonHTMLType.Submit}
                loading={waitingFetch === "password"}
              >
                <CheckSVG />
              </Button>
            </div>
            <Button className={styles.buttonFooter} onClick={handleLogout}>
              Sair da conta
            </Button>
          </>
        )}
      </div>
    </form>
  );
}

export default User;
