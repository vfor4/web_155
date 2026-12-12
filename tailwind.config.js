/** @type {import('tailwindcss').Config} */
export default {
  content: ['./index.html', './src/**/*.{ts,tsx}'],
  theme: {
    extend: {
      colors: { navy: '#17478f', 'navy-dark': '#0c3475', red: '#ed1c2e', mist: '#edf2fa' },
      fontFamily: { sans: ['Arial', 'Helvetica Neue', 'sans-serif'] },
      maxWidth: { site: '1160px' },
    },
  },
  plugins: [],
}
