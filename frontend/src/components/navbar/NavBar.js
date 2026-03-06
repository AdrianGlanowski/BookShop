import { Link } from "react-router-dom"
import "../../css/NavBar.css"
import NavBarElement from "./NavBarElement"

function NavBar(){
    return <nav className="navbar">
        <NavBarLeft/>
        <NavBarRight/>
    </nav>
}

function NavBarLeft(){
    return <div className="navbar-left">
        <img src="assets/book.png" alt="ikonka"/>

        <ul>
        <NavBarElement linkTo="/" text="home"/>
        <NavBarElement linkTo="/favourites" text="favourites"/>
        <NavBarElement linkTo="/mock1" text="mock"/>
        <NavBarElement linkTo="/mock2" text="mock2"/>
        </ul>
    </div> 
}

function NavBarRight(){
    return <ul><NavBarElement linkTo="/account" text="account"/></ul>
}

export default NavBar