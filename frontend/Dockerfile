# Use Node.js version 14 as the base image
FROM node:14

# Set the working directory inside the container
WORKDIR /app

# Copy dependency files first to leverage Docker layer caching
COPY package.json ./
COPY package-lock.json ./

# Install all dependencies (including devDependencies)
RUN npm install

# Copy the rest of the application code into the image
COPY . .

# Build the production-ready version of the app
RUN npm run build

# Expose the port your app runs on (used by Docker for mapping)
EXPOSE 3000

# Define the command to start the application
CMD ["npm", "start"]
