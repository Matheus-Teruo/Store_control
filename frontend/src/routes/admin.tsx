import AdminHeader from "@/components/pagePieces/AdminHeader";
import AdminEventHeader from "@/components/pagePieces/AdminEventHeader";
import Associations from "@/pages/admin/Associations";
import Cards from "@/pages/admin/Cards";
import Stands from "@/pages/admin/Stands";
import Registers from "@/pages/admin/Registers";
import Tags from "@/pages/admin/Tags";
import Volunteers from "@/pages/admin/Volunteers";
import { Route, Routes } from "react-router-dom";
import Events from "@/pages/admin/Events";

function AdminRoutesComponent() {
  return (
    <Routes>
      <Route path="tags" element={<Tags />} />
      <Route path="" element={<AdminEventHeader />}>
        <Route path="events" element={<Events />} />
      </Route>
      <Route path="" element={<AdminHeader />}>
        <Route path="associations" element={<Associations />} />
        <Route path="cards" element={<Cards />} />
        <Route path="stands" element={<Stands />} />
        <Route path="registers" element={<Registers />} />
        <Route path="volunteers" element={<Volunteers />} />
      </Route>
    </Routes>
  );
}

export default AdminRoutesComponent;
