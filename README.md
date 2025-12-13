# Panograph
Panograph is an open-source, high-performance vector database designed for modern AI and observability workloads. It specializes in semantic similarity search over distributed tracing and log data, enabling hybrid queries that combine vector search with time-series analytics for root cause analysis in complex systems.

RU
````
Что каждый модуль делает в конечной системе:
Модуль  	Аналогия    	    Что делает
core    	Фундамент   	    Базовые модели, исключения, утилиты

wal     	Журнал операций 	Гарантирует, что данные не потеряются
storage 	Хранилище       	Работает с диском, управляет коллекциями
index   	Поисковый индекс    Быстро находит похожие векторы
server  	Фасад           	Принимает запросы от сети
client  	Интерфейс       	Упрощает работу для Java-разработчиков
````