import React, { useState } from 'react';
import axios from 'axios';
import moment from 'moment';
import _ from 'lodash';

export default function App() {
  const [recipe, setRecipe] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [history, setHistory] = useState([]);

  const surprise = async () => {
    setLoading(true);
    setError(null);
    try {
      const { data } = await axios.get('/api/cookies/surprise');
      setRecipe(data);
      setHistory((h) => _.take([{ name: data.name, at: moment().format('HH:mm:ss') }, ...h], 5));
    } catch (e) {
      setError('Could not reach the API. Is the backend running on :8080?');
    } finally {
      setLoading(false);
    }
  };

  return (
    <main>
      <h1>🍪 Cookie Surprise</h1>
      <button onClick={surprise} disabled={loading}>{loading ? 'Baking…' : 'Surprise me'}</button>
      {error && <p className="error">{error}</p>}
      {recipe && (
        <section className="card">
          <h2>{recipe.name}</h2>
          <p>Makes {recipe.yield} · {recipe.bakeTempCelsius}°C · {recipe.bakeMinutes} min</p>
          <h3>Ingredients</h3>
          <ul>{recipe.ingredients.map((i) => <li key={i}>{i}</li>)}</ul>
          <h3>Steps</h3>
          <ol>{recipe.steps.map((s) => <li key={s}>{s}</li>)}</ol>
        </section>
      )}
      {history.length > 0 && (
        <aside>
          <h3>Recent surprises</h3>
          <ul>{history.map((h, i) => <li key={i}>{h.at} – {h.name}</li>)}</ul>
        </aside>
      )}
      <footer><a href="http://localhost:8080/swagger-ui.html" target="_blank" rel="noreferrer">Swagger API docs</a></footer>
    </main>
  );
}
