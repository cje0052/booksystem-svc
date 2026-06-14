CREATE TABLE booksystem.bookEntity (
                                 id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                 author VARCHAR2(255) NOT NULL,
                                 available NUMBER(1) DEFAULT 1 NOT NULL,
                                 title VARCHAR2(255) NOT NULL
);