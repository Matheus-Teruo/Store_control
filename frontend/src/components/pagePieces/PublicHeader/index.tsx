import styles from "./PublicHeader.module.scss";
import { Link, Outlet, useLocation } from "react-router-dom";
import Logo from "@/assets/image/LogoStoreControl.png";

function PublicHeader() {
  const location = useLocation();
  return (
    <div>
      <div className={styles.headerBackground}>
        <div className={styles.header}>
          <Link to="/" className={styles.linkLogo}>
            <img
              src={Logo}
              alt="Logo: imagem circular com um rosto de raposa no meio"
            />
          </Link>
          <ul className={styles.navigate}>
            <Link to="/calendar">
              <h2
                className={`${styles.title} ${location.pathname === "/calendar" && styles.selected}`}
              >
                Calendário
              </h2>
            </Link>
          </ul>
          <div className={styles.spaceHolder} />
        </div>
      </div>
      <Outlet />
    </div>
  );
}

export default PublicHeader;
