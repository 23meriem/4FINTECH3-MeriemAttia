FROM node:22-alpine AS build
WORKDIR /app
COPY package*.json ./
RUN npm install
COPY . .
RUN npm run build
# Copie le build quel que soit le nom du projet (dist/<nom>/browser ou dist/<nom>)
RUN mkdir -p /out && (cp -r dist/*/browser/. /out/ 2>/dev/null || cp -r dist/*/. /out/)

FROM nginx:alpine
COPY --from=build /out /usr/share/nginx/html
COPY nginx.conf /etc/nginx/conf.d/default.conf
EXPOSE 80
