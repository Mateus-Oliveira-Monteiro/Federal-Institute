import { useState } from 'react'
import './App.css'

function Counter({title}) {
  const [count, setCount] = useState(0)

  return (
    <>
      <div className="card">
        <h2>Jogador: {title}</h2>
        <button onClick={() => setCount((count) => count + 1)}>
          count is {count}
        </button>
        <p>
          Edit <code>src/App.jsx</code> and save to test HMR
        </p>
      </div>
    </>
  )
}

export default Counter
