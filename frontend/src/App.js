import './App.css';
import { Routes, Route } from 'react-router-dom';
import Books from "./pages/Books"
import Favourites from './pages/Favourites';
import NavBar from "./components/navbar/NavBar"
function App() {
  return (
    <>
    <NavBar/>
    <Routes>
      <Route path='/' element={<Books />}/>
      <Route path='/favourites' element={<Favourites />}/>
    </Routes>
    </>
  )
}

export default App;
