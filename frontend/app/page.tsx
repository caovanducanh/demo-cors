"use client";

import { useEffect, useState } from "react";

type Product = {
  id: number;
  name: string;
  price: number;
};

const API_URL = process.env.NEXT_PUBLIC_PRODUCTS_API ?? "http://localhost:8080/products";

export default function HomePage() {
  const [products, setProducts] = useState<Product[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  const loadProducts = async (useCredentials: boolean) => {
    setLoading(true);
    setError(null);

    try {
      const response = await fetch(API_URL, {
        method: "GET",
        credentials: useCredentials ? "include" : "omit"
      });

      if (!response.ok) {
        throw new Error(`HTTP ${response.status}`);
      }

      const data: Product[] = await response.json();
      setProducts(data);
    } catch (err) {
      const message = err instanceof Error ? err.message : "Unknown error";
      setProducts([]);
      setError(message);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    // Default demo requirement: fetch without credentials.
    loadProducts(false);
  }, []);

  return (
    <main className="container">
      <h1>CORS Demo: Next.js - Spring Boot</h1>
      <p className="hint">API URL: {API_URL}</p>

      <div className="actions">
        <button onClick={() => loadProducts(false)}>Fetch (credentials: omit)</button>
        <button className="secondary" onClick={() => loadProducts(true)}>
          Fetch (credentials: include)
        </button>
      </div>

      {loading && <p>Loading...</p>}
      {error && (
        <p className="error">
          Fetch failed in browser: {error}. If this is a CORS issue, see DevTools Console/Network.
        </p>
      )}

      {!loading && !error && (
        <ul className="productList">
          {products.map((product) => (
            <li key={product.id}>
              <span>{product.name}</span>
              <strong>${product.price.toFixed(2)}</strong>
            </li>
          ))}
        </ul>
      )}
    </main>
  );
}
