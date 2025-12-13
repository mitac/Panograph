# Panograph
Panograph is an open-source, high-performance vector database designed for modern AI and observability workloads. It specializes in semantic similarity search over distributed tracing and log data, enabling hybrid queries that combine vector search with time-series analytics for root cause analysis in complex systems.

RU

высокопроизводительная векторная база данных с открытым исходным кодом, 
разработанная для современных задач искусственного интеллекта и мониторинга. 
Она специализируется на поиске семантического сходства в распределенных данных трассировки и журналов, 
позволяя выполнять гибридные запросы, сочетающие векторный поиск с анализом временных рядов 
для выявления первопричин в сложных системах.

## Поток данных между модулями:
````
Client → Server → Core → Storage/Index
↑
WAL (гарантирует запись)
````
## Что каждый модуль делает в конечной системе:
````
Модуль  	Аналогия    	    Что делает
core    	Фундамент   	    Базовые модели, исключения, утилиты

wal     	Журнал операций 	Гарантирует, что данные не потеряются
storage 	Хранилище       	Работает с диском, управляет коллекциями
index   	Поисковый индекс    Быстро находит похожие векторы
server  	Фасад           	Принимает запросы от сети
client  	Интерфейс       	Упрощает работу для Java-разработчиков
````

## 📊 Реальные аналоги в мире БД
````
core ≈ pg_catalog в PostgreSQL (системные таблицы)
wal ≈ WAL в PostgreSQL/журналы в Kafka
storage ≈ InnoDB в MySQL/Storage Engine
index ≈ GiST/GIN индексы в PostgreSQL
server ≈ Postgres backend processes
client ≈ JDBC драйвер для PostgreSQL
````

## 🚀 Как это работает вместе
````
Запускается сервер (server модуль)
Сервер использует core для моделей
Операции пишутся в WAL для надежности
Данные сохраняются в storage
Индексы обновляются в index модуле
Клиенты подключаются через client модуль
````