import { Link } from "react-router-dom";

function NavBarElement({linkTo, text}){
    return <li className="navbar-element"><Link  to={linkTo}>{text}</Link></li>
}

export default NavBarElement