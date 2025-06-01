export interface BookQuery extends PageQuery {
  bookName?: string;
  author?: string;
  publisher?: string;
  claimState?: string | number;
}

export interface BookVO {
  id?: number;
  unit: string;
  bookName: string;
  author: string;
  authorJson: string;
  authorAffiliation: string;
  category: string;
  totalWords: number;
  personalWords: number;
  bookType: string;
  publisher: string;
  publishLocation: string;
  isbn: string;
  publishDate: string;
  remarks: string;
  claimState: number;
  file:string|number;
}


export interface BookForm {
  id?: number;
  unit: string;
  bookName: string;
  author: string;
  authorJson: string;
  authorAffiliation: string;
  category: string;
  totalWords: number;
  personalWords: number;
  bookType: string;
  publisher: string;
  publishLocation: string;
  isbn: string;
  publishDate: string;
  remarks: string;
  claimState: number;
  file:string|number;
}
