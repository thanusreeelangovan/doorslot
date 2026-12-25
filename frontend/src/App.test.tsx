import { describe, expect, it } from 'vitest';
import { render, screen } from '@testing-library/react';
import App from './App';

describe('DoorSlot landing page', () => {
  it('renders the product promise and early access status', () => {
    render(<App />);
    expect(screen.getByRole('heading', { name: /your parcel/i })).toBeTruthy();
    expect(screen.getByText(/early access/i)).toBeTruthy();
  });
});
