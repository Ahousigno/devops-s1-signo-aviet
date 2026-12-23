FROM php:8.4-apache
COPY index.php health.php /var/www/html/
EXPOSE 80
