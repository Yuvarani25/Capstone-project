import { createContext, useContext, useState } from "react";

const UIContext = createContext();

export function UIProvider({ children }) {
  const [darkMode, setDarkMode] = useState(false);
  const [sidebarOpen, setSidebarOpen] = useState(false);

  return (
    <UIContext.Provider
      value={{ darkMode, setDarkMode, sidebarOpen, setSidebarOpen }}
    >
      <div className={darkMode ? "dark-theme" : "light-theme"}>
        {children}
      </div>
    </UIContext.Provider>
  );
}

export function useUI() {
  return useContext(UIContext);
}