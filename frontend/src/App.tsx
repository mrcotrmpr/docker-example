import React, { useEffect, useState } from 'react';

const App: React.FC = () => {
    const [data, setData] = useState<string | null>(null);

    useEffect(() => {
        fetch('http://localhost:8080/api/mock')
            .then(response => response.json())
            .then(data => setData(data.message))
            .catch(error => console.error('Error fetching data:', error));
    }, []);

    return (
        <div>
            <h1>Welcome to the Fullstack App</h1>
            {data ? <p>Data from backend: {data}</p> : <p>Loading...</p>}
        </div>
    );
};

export default App;