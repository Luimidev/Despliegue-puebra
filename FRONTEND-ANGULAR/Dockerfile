# Etapa 1: Build
FROM node:20-alpine AS build

WORKDIR /app

# Copiar package.json y package-lock.json
COPY package*.json ./

# Instalar dependencias
RUN npm install

# Copiar todo el proyecto
COPY . .

# Construir la app para producción
RUN npm run build -- --configuration production

# Etapa 2: Servir con Nginx
FROM nginx:alpine

# Copiar la build generada al directorio de Nginx

COPY nginx.conf /etc/nginx/conf.d/default.conf

COPY --from=build /app/dist/API-RENIEC/browser /usr/share/nginx/html


# Exponer el puerto
EXPOSE 80

# Arrancar Nginx
CMD ["nginx", "-g", "daemon off;"]
