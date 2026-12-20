import styles from "./AdminEventHeader.module.scss";
import { Link, useLocation } from "react-router-dom";
import { Outlet } from "react-router-dom";
import Logo from "@/assets/image/LogoStoreControl.png";

function AdminEventHeader() {
  const location = useLocation();

  return (
    <div>
      <div className={styles.background}>
        <div className={styles.header}>
          <div className={styles.base}>
            <Link to="/" className={styles.linkLogo}>
              <img
                src={Logo}
                alt="Logo: imagem circular com um rosto de raposa no meio"
              />
            </Link>
          </div>
          <div className={styles.baseNavigate}>
            <ul className={styles.navigate}>
              <li>
                <Link to="/admin/events">
                  <h3
                    className={`${location.pathname === "/admin/events" && styles.selected}`}
                  >
                    Eventos
                  </h3>
                </Link>
              </li>
            </ul>
          </div>
        </div>
      </div>
      <Outlet />
    </div>
  );
}

export default AdminEventHeader;
