import ProductList from "../components/books/ProductList.js"
import { useState } from "react";
import "../css/SearchBar.css"
import useBookSearch from "../components/books/useBookSearch.js";

function Books(){
    const [query, setQuery] = useState("");
    const [pageNumber, setPageNumber] = useState(0);

    const {books} = useBookSearch(query, pageNumber)
    
    return <>
    <SearchBar query={query} setQuery={setQuery} pageNumber={pageNumber} setPageNumber = {setPageNumber}/>
    <ProductList query={query} books={books}/>
    </>;
}

function SearchBar({query, setQuery, setPageNumber}){
    
    function ignoreSubmit(e){
        e.preventDefault()
    }

    function handleSearch(e){
        setQuery(e.target.value)
        setPageNumber(0);
    }

    return <form className="searchbar" onSubmit={ignoreSubmit}>
        <input 
        type="text" 
        placeholder="What will you read today?"
        value={query}
        onChange={handleSearch}
        />
    </form>
}

export default Books;
