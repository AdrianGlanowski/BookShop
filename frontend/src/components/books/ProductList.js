import "../../css/ProductList.css";


function ProductList({query, books}){

    return <div className="productlist">
        {books.map(book => 
        
        (query === "" ||     
        book.title.toLowerCase().includes(query.toLowerCase()))
        && <Book key={book.id} book={book}/>)}
    </div>;
}



function Book({book}){
    return <div className="book">
        <RenderedPicture path={"assets/Image-not-found.png"} />
        <Title title={book.title}/>
        <Description description={book.averageRating} />
        <LikeButton/>
        </div>; 
} 

const RenderedPicture = (props) => <img src={props.path} alt='Image not rendered'/>
const Title = (props) => <h1>{(props.title.length > 100) ? props.title.slice(0, 100) + "..." : props.title}</h1>
const Description = (props) => <p>Rating: {props.description}</p>
function LikeButton(){
    function onLike(){
        alert("Movie liked!");
    }

    return <button onClick={onLike}>Like!</button>
}

export default ProductList