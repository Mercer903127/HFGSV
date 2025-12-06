export const JSON_GET_OPTIONS: RequestInit = {
  method: 'GET',
  headers: {
    'Accept': 'application/json'
  }
};

export const JSON_POST_OPTIONS : RequestInit = {
	method: 'POST',
	headers: {
		'Content-Type': 'application/json',
		'Accept': 'application/json'
	}
};