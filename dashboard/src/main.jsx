import React from 'react';
import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import{BrowserRouter,Route,Routes} from "react-router-dom";
import './index.css'
import "./style.css";
import Home from './components/Home';
createRoot(document.getElementById('root')).render(
  <React.StrictMode>
    <BrowserRouter>
      <Routes>
        <Route path="/*" Component={Home}/>
      </Routes>
    </BrowserRouter>
  </React.StrictMode>
);
