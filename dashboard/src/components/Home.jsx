import React from "react";

import Dashboard from "./Dashboard";
import TopBar from "./TopBar";
import {Routes,Route} from "react-router-dom";
const Home = () => {
  return (
    <>
      <TopBar />
      <Routes>
        <Route path="/*" Component={Dashboard}></Route>
      </Routes>
    </>
  );
};

export default Home;