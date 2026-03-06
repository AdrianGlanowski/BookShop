import axios from "axios"
import { useEffect, useState} from "react"

function useBookSearch(query, pageNumber){
    const [books, setBooks] = useState([])
    const [error, setError] = useState(false)
    const [hasMore, setHasMore] = useState(false)


    //add errors, and hasMore usage
    useEffect(() => {
        setError(false)
        let cancel
        axios({
            method: 'GET',
            url: "http://localhost:8080/api/v1/books",
            params: {title: query, page: pageNumber},
            cancelToken: new axios.CancelToken(c => cancel = c)
        })
        .then(res => setBooks(previousBooks => {
            return (pageNumber === 0) ? res.data : [...previousBooks, ...res.data]
        }))
        .catch(e => {
            if (axios.isCancel(e)) return
        })
        return () => cancel()
    }, [query, pageNumber])
    return {books}
}

export default useBookSearch